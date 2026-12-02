package com.example.calc;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;
import java.util.function.DoubleBinaryOperator;

/**
 * GET /calculator/api/calc?op=add&a=6&b=3
 *
 * Supported ops: add, subtract, multiply, divide.
 * Responds with JSON: {"operation":"add","a":6.0,"b":3.0,"result":9.0}
 */
@WebServlet("/api/calc")
public class CalculatorServlet extends HttpServlet {

    private static final Map<String, DoubleBinaryOperator> OPERATIONS = Map.of(
            "add", Calculator::add,
            "subtract", Calculator::subtract,
            "multiply", Calculator::multiply,
            "divide", Calculator::divide);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String op = req.getParameter("op");
        String aParam = req.getParameter("a");
        String bParam = req.getParameter("b");

        if (op == null || aParam == null || bParam == null) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, "Parameters 'op', 'a' and 'b' are required");
            return;
        }

        String normalizedOp = op.trim().toLowerCase(Locale.ROOT);
        DoubleBinaryOperator operation = OPERATIONS.get(normalizedOp);
        if (operation == null) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST,
                    "Unsupported operation '" + op + "'. Use add, subtract, multiply or divide");
            return;
        }

        Double a = parseNumber(aParam);
        Double b = parseNumber(bParam);
        if (a == null || b == null) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, "'a' and 'b' must be finite numbers");
            return;
        }

        double result;
        try {
            result = operation.applyAsDouble(a, b);
        } catch (ArithmeticException e) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
            return;
        }

        writeJson(resp, HttpServletResponse.SC_OK, String.format(Locale.ROOT,
                "{\"operation\":\"%s\",\"a\":%s,\"b\":%s,\"result\":%s}",
                normalizedOp, a, b, result));
    }

    private static Double parseNumber(String value) {
        try {
            double d = Double.parseDouble(value.trim());
            return Double.isFinite(d) ? d : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static void writeError(HttpServletResponse resp, int status, String message) throws IOException {
        writeJson(resp, status, "{\"error\":\"" + message.replace("\"", "'") + "\"}");
    }

    private static void writeJson(HttpServletResponse resp, int status, String body) throws IOException {
        resp.setStatus(status);
        resp.setContentType("application/json");
        resp.setCharacterEncoding(StandardCharsets.UTF_8.name());
        resp.getWriter().write(body);
    }
}
