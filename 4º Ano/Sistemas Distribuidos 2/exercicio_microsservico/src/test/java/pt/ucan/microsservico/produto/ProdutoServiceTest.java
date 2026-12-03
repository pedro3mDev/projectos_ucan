package pt.ucan.microsservico.produto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository repository;

    @InjectMocks
    private ProdutoService service;

    @Test
    void criaProduto() {
        ProdutoRequest request = new ProdutoRequest(
                "Teclado",
                "Teclado mecânico",
                new BigDecimal("25.50"),
                10
        );
        when(repository.save(any(Produto.class))).thenAnswer(invocation -> {
            Produto produto = invocation.getArgument(0);
            return produto;
        });

        ProdutoResponse response = service.criar(request);

        assertEquals("Teclado", response.nome());
        assertEquals(new BigDecimal("25.50"), response.preco());
        verify(repository).save(any(Produto.class));
    }

    @Test
    void falhaQuandoProdutoNaoExiste() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProdutoNaoEncontradoException.class, () -> service.buscarPorId(99L));
    }
}
