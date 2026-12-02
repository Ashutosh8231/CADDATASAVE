package com.cag.datasave.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.cag.datasave.model.bio.ExpNote;

import java.util.List;
 
public interface ExpNoteRepository extends JpaRepository<ExpNote, Integer> {
 
    /** All notes of one booking, newest first. */
    List<ExpNote> findByExpBookedIdOrderByNoteDateDesc(Integer expBookedId);
 
    /** Pending notes waiting for a user. */
    List<ExpNote> findBySendToIdAndPendingTrueOrderByNoteDateDesc(String sendToId);
 
    List<ExpNote> findByExpBookedIdAndFinYear(Integer expBookedId, String finYear);
}
 