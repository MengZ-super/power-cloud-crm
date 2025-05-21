package com.kurise.dlyk.clue;

import com.kurise.dlyk.service.ClueService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ClueTest {

    @Autowired
    private ClueService clueService;
    @Test
    void testDeleteClue(){
        clueService.deleteClueById(1);
    }
}
