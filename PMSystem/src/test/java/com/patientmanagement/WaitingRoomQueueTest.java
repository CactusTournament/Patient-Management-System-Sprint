package com.patientmanagement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WaitingRoomQueueTest {

    @Test
    void testAddPatient() {
        WaitingRoomQueue queue = new WaitingRoomQueue();
        Patient p = new Patient(1, "Alice", "Flu");

        queue.addPatient(p);

        assertFalse(queue.isEmpty());
        assertEquals(1, queue.getAllPatients().size());
        assertEquals("Alice", queue.getAllPatients().get(0).getName());
    }

    @Test
    void testServeNextPatient() {
        WaitingRoomQueue queue = new WaitingRoomQueue();
        Patient p1 = new Patient(1, "Alice", "Flu");
        Patient p2 = new Patient(2, "Bob", "Cold");

        queue.addPatient(p1);
        queue.addPatient(p2);

        Patient served = queue.serveNextPatient();

        assertEquals("Alice", served.getName());
        assertEquals(1, queue.getAllPatients().size());
        assertEquals("Bob", queue.getAllPatients().get(0).getName());
    }

    @Test
    void testServeNextPatientWhenEmpty() {
        WaitingRoomQueue queue = new WaitingRoomQueue();
        assertNull(queue.serveNextPatient());
    }

    @Test
    void testInsertEmergencyPatientValidPosition() {
        WaitingRoomQueue queue = new WaitingRoomQueue();
        Patient p1 = new Patient(1, "Alice", "Flu");
        Patient p2 = new Patient(2, "Bob", "Cold");
        Patient emergency = new Patient(99, "Emergency", "Critical");

        queue.addPatient(p1);
        queue.addPatient(p2);

        boolean inserted = queue.insertEmergencyPatient(emergency, 1);

        assertTrue(inserted);
        assertEquals("Alice", queue.getAllPatients().get(0).getName());
        assertEquals("Emergency", queue.getAllPatients().get(1).getName());
        assertEquals("Bob", queue.getAllPatients().get(2).getName());
    }

    @Test
    void testInsertEmergencyPatientInvalidPosition() {
        WaitingRoomQueue queue = new WaitingRoomQueue();
        Patient emergency = new Patient(99, "Emergency", "Critical");

        boolean inserted = queue.insertEmergencyPatient(emergency, 5);

        assertFalse(inserted);
        assertTrue(queue.isEmpty());
    }
}