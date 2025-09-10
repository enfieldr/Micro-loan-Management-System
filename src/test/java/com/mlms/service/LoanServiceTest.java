import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.mlms.dao.LoanDAO;
import com.mlms.model.Loan;
import com.mlms.service.LoanService;

public class LoanServiceTest {

    @InjectMocks
    private LoanService loanService;

    @Mock
    private LoanDAO loanDAO;

    private Loan loan;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        loan = new Loan();
        loan.setLoan_id(1);
        loan.setCust_id(1);
        loan.setAmount(50000);
        loan.setInterest_rate(12);
        loan.setTerm_months(12);
        loan.setStatus("PENDING");
    }

    @Test
    public void testApplyForLoan() {
        when(loanDAO.save(loan)).thenReturn(loan);
        Loan result = loanService.applyForLoan(loan);
        assertNotNull(result);
        assertEquals(loan.getAmount(), result.getAmount());
        verify(loanDAO, times(1)).save(loan);
    }

    @Test
    public void testApproveLoan() {
        when(loanDAO.findById(1)).thenReturn(Optional.of(loan));
        loanService.approveLoan(1);
        assertEquals("APPROVED", loan.getStatus());
        verify(loanDAO, times(1)).update(loan);
    }

    @Test
    public void testGetLoanById() {
        when(loanDAO.findById(1)).thenReturn(Optional.of(loan));
        Loan result = loanService.getLoanById(1);
        assertNotNull(result);
        assertEquals(loan.getLoan_id(), result.getLoan_id());
        verify(loanDAO, times(1)).findById(1);
    }

    @Test
    public void testGenerateRepaymentSchedule() {
        // Assuming the method generates a repayment schedule
        String schedule = loanService.generateRepaymentSchedule(loan);
        assertNotNull(schedule);
        assertTrue(schedule.contains("EMI"));
    }
}