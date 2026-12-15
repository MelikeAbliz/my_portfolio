
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

public class PaymentServiceTest {

    @Test
    void shouldProcessSuccessfulPayment() {

        PaymentGateway gateway = mock(PaymentGateway.class);

        when(gateway.charge(100.0)).thenReturn(true);

        PaymentService service = new PaymentService(gateway);

        boolean result = service.processPayment(100.0);

        assertTrue(result);

        verify(gateway).charge(100.0);
    }

    @Test
    void shouldRejectFailedPayment() {

        PaymentGateway gateway = mock(PaymentGateway.class);

        when(gateway.charge(100.0)).thenReturn(false);

        PaymentService service = new PaymentService(gateway);

        boolean result = service.processPayment(100.0);

        assertFalse(result);

        verify(gateway).charge(100.0);
    }
}
