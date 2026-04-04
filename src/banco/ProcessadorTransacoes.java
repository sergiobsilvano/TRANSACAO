package banco;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ProcessadorTransacoes {

    public static void main(String[] args) throws Exception {

        List<Transacao> lista = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("transacoes.csv"));
        String linha;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        while ((linha = br.readLine()) != null) {
            String[] p = linha.split(",");

            Transacao t = new Transacao(
                    p[0],
                    p[1],
                    p[2],
                    p[3],
                    p[4],
                    p[5],
                    LocalDateTime.parse(p[6], formatter),
                    Double.parseDouble(p[7])
            );

            lista.add(t);
        }

        br.close();

        Set<Transacao> semDuplicados = new HashSet<>(lista);

        Map<String, List<Transacao>> porTitular = new HashMap<>();

        for (Transacao t : semDuplicados) {
            porTitular
                    .computeIfAbsent(t.titular, k -> new ArrayList<>())
                    .add(t);
        }

        for (String titular : porTitular.keySet()) {

            List<Transacao> transacoes = porTitular.get(titular);

            transacoes.sort(Comparator.comparing(t -> t.dataHora));

            double saldo = 0;

            for (Transacao t : transacoes) {
                if (t.tipo.equalsIgnoreCase("DEPOSITO")) {
                    saldo += t.valor;
                } else if (t.tipo.equalsIgnoreCase("SAQUE")) {
                    saldo -= t.valor;
                }
            }

            System.out.println("Titular: " + titular);
            System.out.println("Saldo final: " + saldo);
            System.out.println("----------------------");
        }
    }
}