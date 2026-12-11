package lab.loja.pagamentos.dominio;

/** Interno ao módulo: fora daqui o resultado só existe como evento. */
public record ResultadoCobranca(StatusCobranca status, String idTransacaoGateway) {
    public static ResultadoCobranca aprovada(String id) { return new ResultadoCobranca(StatusCobranca.APROVADA, id); }
    public static ResultadoCobranca recusada(String id) { return new ResultadoCobranca(StatusCobranca.RECUSADA, id); }
    public static ResultadoCobranca indeterminada()     { return new ResultadoCobranca(StatusCobranca.INDETERMINADA, null); }
}
