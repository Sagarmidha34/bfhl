package com.sagar.bfhl;

import com.sagar.bfhl.dto.RequestDTO;
import com.sagar.bfhl.dto.ResponseDTO;
import com.sagar.bfhl.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BfhlServiceTest {

    @Autowired
    private BfhlService bfhlService;

    @Test
    void testExampleA() {

        RequestDTO request = new RequestDTO();
        request.setData(List.of("a","1","334","4","R","$"));

        ResponseDTO response = bfhlService.process(request);

        assertTrue(response.isIs_success());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcat_string());
        assertEquals(List.of("334","4"), response.getEven_numbers());
        assertEquals(List.of("1"), response.getOdd_numbers());

    }

    @Test
    void testExampleC() {

        RequestDTO request = new RequestDTO();
        request.setData(List.of("A","ABCD","DOE"));

        ResponseDTO response = bfhlService.process(request);

        assertEquals("EoDdCbAa", response.getConcat_string());
        assertEquals("0", response.getSum());

    }

    @Test
    void testEmptyArray() {

        RequestDTO request = new RequestDTO();
        request.setData(new ArrayList<>());

        ResponseDTO response = bfhlService.process(request);

        assertEquals("0", response.getSum());
        assertTrue(response.getEven_numbers().isEmpty());
        assertTrue(response.getOdd_numbers().isEmpty());

    }
}