package com.yispl.statement.controller;

import org.springframework.web.bind.annotation.RestController;

import com.yispl.statement.service.CMODService;
import com.yispl.statement.service.PdfService;
import com.yispl.statement.service.StatementService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.io.IOException;
@RestController
// @RequestMapping("/api/v1")
public class StatementController {
    @Autowired
    private CMODService cmod;
    @Autowired
    private PdfService pdfService;
    @Autowired
    private StatementService statementService;
    @GetMapping("/")
    public String getMethodHome() {
        return "Server is up and running on port 8080";
    }
    @PostMapping("/statements/generate")
    public String generateStatement(@RequestBody StatementRequest statementRequest) throws IOException {
      //  RequestBody
      
      statementService.getStatementStatus(statementRequest.getCustomerId(), statementRequest.getAccountNumber(), statementRequest.getFromDate(), statementRequest.getToDate());
      String statementId = pdfService.generatePdf("Statement generated for Customer ID: " + statementRequest.getCustomerId() + " Account Number: " + statementRequest.getAccountNumber() + " from " + statementRequest.getFromDate() + " to " + statementRequest.getToDate(), statementRequest.getCustomerId(), statementRequest.getAccountNumber(), statementRequest.getFromDate(), statementRequest.getToDate());
      return "Statement ID: "+statementId;
    }
    
    @GetMapping("/statements/{customerId}/{statementId}")
    public ResponseEntity<byte[]> getStatement(@PathVariable String customerId,@PathVariable String statementId) throws IOException {
        
        byte[] pdfContent = cmod.getStatement(customerId, statementId);
        if(pdfContent == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(ContentDisposition.attachment()
                .filename("statement_"+statementId+".pdf").build());
        
        
        return new ResponseEntity<>(pdfContent,headers, HttpStatus.OK);
    }
    
}