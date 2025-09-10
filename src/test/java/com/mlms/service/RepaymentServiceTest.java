import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.mlms.dao.RepaymentDAO;
import com.mlms.model.Repayment;
import com.mlms.service.RepaymentService;

public class RepaymentServiceTest {

    @InjectMocks
    private RepaymentService repaymentService;

    @Mock
    private RepaymentDAO repaymentDAO;

    private Repayment repayment;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        repayment = new Repayment();
        repayment.setRepayId(1);
        repayment.setLoanId(1);
        repayment.setDueDate(LocalDate.now().plusDays(30));
        repayment.setAmountDue(5000.0);
        repayment.setAmountPaid(0.0);
        repayment.setPenalty(0.0);
    }

    @Test
    public void testAddRepayment() {
        when(repaymentDAO.save(repayment)).thenReturn(repayment);
        Repayment savedRepayment = repaymentService.addRepayment(repayment);
        assertNotNull(savedRepayment);
        assertEquals(1, savedRepayment.getRepayId());
    }

    @Test
    public void testGetRepaymentById() {
        when(repaymentDAO.findById(1)).thenReturn(Optional.of(repayment));
        Optional<Repayment> foundRepayment = repaymentService.getRepaymentById(1);
        assertTrue(foundRepayment.isPresent());
        assertEquals(1, foundRepayment.get().getRepayId());
    }

    @Test
    public void testUpdateRepayment() {
        repayment.setAmountPaid(5000.0);
        when(repaymentDAO.findById(1)).thenReturn(Optional.of(repayment));
        when(repaymentDAO.save(repayment)).thenReturn(repayment);
        Repayment updatedRepayment = repaymentService.updateRepayment(repayment);
        assertEquals(5000.0, updatedRepayment.getAmountPaid());
    }

    @Test
    public void testDeleteRepayment() {
        doNothing().when(repaymentDAO).deleteById(1);
        repaymentService.deleteRepayment(1);
        verify(repaymentDAO, times(1)).deleteById(1);
    }
}