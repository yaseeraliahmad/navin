package com.yispl.statement.service;
import java.io.IOException;

import org.springframework.stereotype.Service;

@Service
public class CMODService {
    public byte[] getStatement(String customerId, String statementId) throws IOException {
        if(java.nio.file.Files.notExists(
            java.nio.file.Paths.get("./statements_dir/statement_"+customerId+"_"+statementId+".pdf")
        )) {
            return null;
        }
        byte[] pdfContent = java.nio.file.Files.readAllBytes(
            java.nio.file.Paths.get("./statements_dir/statement_"+customerId+"_"+statementId+".pdf")
        );
        
        return pdfContent;
    }
}
