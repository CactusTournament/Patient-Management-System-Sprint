package com.patientmanagement;

public class PatientHistory {

    private static class Node {
        PatientRecord data;
        Node next;
        Node prev;

        Node(PatientRecord data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private Node current;

    public PatientHistory() {
        this.head = null;
        this.tail = null;
        this.current = null;
    }

    // Add a new record to the end (newest)
    public void addRecord(PatientRecord record) {
        Node node = new Node(record);

        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }

        current = tail; // move pointer to newest
    }

    // Return the current record
    public PatientRecord getCurrent() {
        return current != null ? current.data : null;
    }

    // Move forward in history
    public PatientRecord next() {
        if (current != null && current.next != null) {
            current = current.next;
            return current.data;
        }
        return null; // cannot move past newest
    }

    // Move backward in history
    public PatientRecord previous() {
        if (current != null && current.prev != null) {
            current = current.prev;
            return current.data;
        }
        return null; // cannot move past oldest
    }

    // Jump to newest record
    public PatientRecord getNewest() {
        current = tail;
        return tail != null ? tail.data : null;
    }

    // Jump to oldest record
    public PatientRecord getOldest() {
        current = head;
        return head != null ? head.data : null;
    }

    public boolean isEmpty() {
        return head == null;
    }
}