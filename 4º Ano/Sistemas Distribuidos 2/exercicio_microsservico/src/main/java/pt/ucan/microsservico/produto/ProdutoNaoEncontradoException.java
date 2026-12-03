package pt.ucan.microsservico.produto;

public class ProdutoNaoEncontradoException extends RuntimeException {

    public ProdutoNaoEncontradoException(Long id) {
        super("Produto com id " + id + " não foi encontrado.");
    }
}
