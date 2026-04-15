package com.payroll;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PayrollServiceTest {

    @Test
    void testAddEmployee() {

        PayrollService service = new PayrollService();
        String result = service.addEmployee("Kiruthika", 50000);

        assertEquals("Employee Added", result);
    }
}