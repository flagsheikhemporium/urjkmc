// free signals: https://194-242-56-10.sslip.io/m/gh
package ca.feedline.web;

public class UnknownQueryParameterException extends RuntimeException {
    private final String parameter;

    public UnknownQueryParameterException(String parameter) {
        super("Unknown query parameter: " + parameter);
        this.parameter = parameter;
    }

    public String getParameter() {
        return parameter;
    }
}
