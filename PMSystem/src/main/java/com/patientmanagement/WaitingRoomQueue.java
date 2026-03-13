package com.patientmanagement;

import java.util.LinkedList;
import java.util.List;

public class WaitingRoomQueue {

    private final LinkedList<Patient> queue;

    public WaitingRoomQueue() {
        this.queue = new LinkedList<>();
    }

    // Add patient to the end of the queue
    public void addPatient(Patient patient) {
        queue.addLast(patient);
    }

    // Serve (remove) the next patient
    public Patient serveNextPatient() {
        if (queue.isEmpty()) {
            return null;
        }
        return queue.removeFirst();
    }

    // Insert emergency patient at a specific position
    public boolean insertEmergencyPatient(Patient patient, int position) {
        if (position < 0 || position > queue.size()) {
            return false;
        }
        queue.add(position, patient);
        return true;
    }

    // Return a copy of all patients
    public List<Patient> getAllPatients() {
        return new LinkedList<>(queue);
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}