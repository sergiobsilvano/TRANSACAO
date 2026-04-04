package banco;

import java.time.LocalDateTime;
import java.util.Objects;

public class Transacao {
    String agencia;
    String conta;
    String banco;
    String titular;
    String tipo;
    String operador;
    LocalDateTime dataHora;
    double valor;

    public Transacao(String agencia, String conta, String banco, String titular,
                     String tipo, String operador, LocalDateTime dataHora, double valor) {
        this.agencia = agencia;
        this.conta = conta;
        this.banco = banco;
        this.titular = titular;
        this.tipo = tipo;
        this.operador = operador;
        this.dataHora = dataHora;
        this.valor = valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transacao)) return false;
        Transacao that = (Transacao) o;
        return Double.compare(that.valor, valor) == 0 &&
                Objects.equals(tipo, that.tipo) &&
                Objects.equals(operador, that.operador) &&
                Objects.equals(dataHora, that.dataHora);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, tipo, operador, dataHora);
    }
}