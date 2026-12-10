package vn.sof309.demau2.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DienServiceTest {
    private DienService service;

    @BeforeEach
    void setUp() { service = new DienService(); }

    // Equivalence partitioning: representative values are interior values, not boundaries.
    @Test void equivalenceLowTierRepresentativeA() { assertEquals(1_800, service.tinhDonGia(10)); }
    @Test void equivalenceLowTierRepresentativeB() { assertEquals(1_800, service.tinhDonGia(35)); }
    @Test void equivalenceMiddleTierRepresentativeA() { assertEquals(2_000, service.tinhDonGia(70)); }
    @Test void equivalenceMiddleTierRepresentativeB() { assertEquals(2_000, service.tinhDonGia(90)); }
    @Test void equivalenceHighTierRepresentative() { assertEquals(2_500, service.tinhDonGia(150)); }
    @Test void equivalenceNegativePartitionIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.tinhDonGia(-10));
    }

    // Boundary-value analysis: each value is distinct from the equivalence cases above.
    @Test void boundaryMinusOneKwhIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.tinhDonGia(-1));
    }
    @Test void boundaryZeroIsAccepted() { assertEquals(1_800, service.tinhDonGia(0)); }
    @Test void boundaryOneKwh() { assertEquals(1_800, service.tinhDonGia(1)); }
    @Test void boundaryFortyNineKwh() { assertEquals(1_800, service.tinhDonGia(49)); }
    @Test void boundaryFiftyKwh() { assertEquals(1_800, service.tinhDonGia(50)); }
    @Test void boundaryFiftyOneKwh() { assertEquals(2_000, service.tinhDonGia(51)); }
    @Test void boundaryFiftyTwoKwh() { assertEquals(2_000, service.tinhDonGia(52)); }
    @Test void boundaryNinetyNineKwh() { assertEquals(2_000, service.tinhDonGia(99)); }
    @Test void boundaryOneHundredKwh() { assertEquals(2_000, service.tinhDonGia(100)); }
    @Test void boundaryOneHundredOneKwh() { assertEquals(2_500, service.tinhDonGia(101)); }
}
