package vn.sof309.demau2.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import vn.sof309.demau2.model.Xe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class XeServiceTest {
    private XeService service;

    @BeforeEach
    void setUp() {
        service = new XeService();
        service.themXe(new Xe("XE01", "Sedan cu", "Toyota", 2020, 600));
    }

    // Equivalence partitioning: representative prices stay away from 100 and 5000.
    @Test void equivalenceValidPriceRepresentativeA() { assertUpdatedPrice(250); }
    @Test void equivalenceValidPriceRepresentativeB() { assertUpdatedPrice(2_000); }
    @Test void equivalenceValidPriceRepresentativeC() { assertUpdatedPrice(4_500); }
    @Test void equivalencePriceBelowValidPartitionIsRejected() { assertRejectedPrice(80); }
    @Test void equivalencePriceAboveValidPartitionIsRejected() { assertRejectedPrice(5_500); }

    // Boundary values are separate from the equivalence-partition test values.
    @Test void boundaryJustBelowMinimumIsRejected() { assertRejectedPrice(99); }
    @Test void boundaryMinimumIsAccepted() { assertUpdatedPrice(100); }
    @Test void boundaryJustAboveMinimumIsAccepted() { assertUpdatedPrice(101); }
    @Test void boundaryJustBelowMaximumIsAccepted() { assertUpdatedPrice(4_999); }
    @Test void boundaryMaximumIsAccepted() { assertUpdatedPrice(5_000); }
    @Test void boundaryJustAboveMaximumIsRejected() { assertRejectedPrice(5_001); }

    @Test
    void validateRejectsUpdateWhenCarCodeDoesNotExist() {
        Xe xeMoi = new Xe("XE99", "Xe moi", "Honda", 2025, 900);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.suaXe(xeMoi)
        );

        assertEquals("Mã xe không tồn tại.", exception.getMessage());
        assertEquals("Sedan cu", service.timXe("XE01").orElseThrow().getTenXe());
    }

    private void assertUpdatedPrice(float giaBan) {
        Xe updated = new Xe("XE01", "Xe cap nhat", "Toyota", 2024, giaBan);
        service.suaXe(updated);
        assertEquals(giaBan, service.timXe("XE01").orElseThrow().getGiaBan());
    }

    private void assertRejectedPrice(float giaBan) {
        Xe updated = new Xe("XE01", "Xe cap nhat", "Toyota", 2024, giaBan);
        assertThrows(IllegalArgumentException.class, () -> service.suaXe(updated));
        assertEquals(600, service.timXe("XE01").orElseThrow().getGiaBan());
    }
}
