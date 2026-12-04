

package rw.auca.import_product_tax_system.controller;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;



import rw.auca.import_product_tax_system.service.DashboardService;

@RestController 
@RequestMapping ("/api/dashboard")
public class DashboardController  {
    
    @Autowired 
    private DashboardService dashboardService;

    @GetMapping ("/summary")
    public ResponseEntity<Map<String, Long>> getSummary() {
        return new ResponseEntity<>(dashboardService.getSummary() , HttpStatus.OK);
    }
}

