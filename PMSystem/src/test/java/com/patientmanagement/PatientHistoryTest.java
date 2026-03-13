package com.patientmanagement;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class PatientHistoryTest {

    @Test
    void testAddRecordAndGetNewest() {
        PatientHistory history = new PatientHistory();

        PatientRecord r1 = new PatientRecord(LocalDate.now(), "Flu", "Rest");
        PatientRecord r2 = new PatientRecord(LocalDate.now(), "Cold", "Medication");

        history.addRecord(r1);
        history.addRecord(r2);

        assertEquals(r2, history.getNewest());
    }

    @Test
    void testGetOldest() {
        PatientHistory history = new PatientHistory();

        PatientRecord r1 = new PatientRecord(LocalDate.now(), "Flu", "Rest");
        PatientRecord r2 = new PatientRecord(LocalDate.now(), "Cold", "Medication");

        history.addRecord(r1);
        history.addRecord(r2);

        assertEquals(r1, history.getOldest());
    }

    @Test
    void testNextAndPreviousNavigation() {
        PatientHistory history = new PatientHistory();

        PatientRecord r1 = new PatientRecord(LocalDate.now(), "Flu", "Rest");
        PatientRecord r2 = new PatientRecord(LocalDate.now(), "Cold", "Medication");
        PatientRecord r3 = new PatientRecord(LocalDate.now(), "Injury", "Bandage");

        history.addRecord(r1);
        history.addRecord(r2);
        history.addRecord(r3);

        assertEquals(r3, history.getCurrent());

        assertEquals(r2, history.previous());
        assertEquals(r1, history.previous());
        assertNull(history.previous());

        assertEquals(r2, history.next());
        assertEquals(r3, history.next());
        assertNull(history.next());
    }

    @Test
    void testEmptyHistory() {
        PatientHistory history = new PatientHistory();
        assertTrue(history.isEmpty());
        assertNull(history.getCurrent());
        assertNull(history.getNewest());
        assertNull(history.getOldest());
    }
}