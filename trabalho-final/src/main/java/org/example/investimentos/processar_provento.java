package org.example.investimentos;

import org.example.sistemaDAO.*;
import org.example.user.carteira;

import java.util.List;

public class processar_provento {

    private final proventoDAO proventoDAO = new proventoDAO();
    private final carteiraDAO carteiraDAO = new carteiraDAO();
    private final movimentacaoDAO depositarcredito = new movimentacaoDAO();
    private final historico_proventoDAO historicoDAO = new historico_proventoDAO();     // Para registrar o extrato

    public void processarProventos() throws Exception {

        List<Provento> proventosPendentes = proventoDAO.consultarPendentes();

        for (Provento provento : proventosPendentes) {

            List<carteira> detentores = carteiraDAO.getDetentores(provento.getId_ativo());

            for (carteira carteira : detentores) {

                int quantidade = carteira.getQuantidade();
                double valorTotal = provento.getValor_cota() * quantidade;
                int idUsuario = carteira.getId_usuario();

                depositarcredito.depositarPorId(valorTotal, idUsuario);

                historicoDAO.registrarPagamento(idUsuario, provento.getId(), valorTotal, quantidade);
            }
            proventoDAO.marcarComoProcessado(provento.getId());
        }

    }
}
