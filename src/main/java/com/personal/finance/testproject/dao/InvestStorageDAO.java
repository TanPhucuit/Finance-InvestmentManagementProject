package com.personal.finance.testproject.dao;

import com.personal.finance.testproject.model.InvestStorage;
import java.util.List;
import java.math.BigDecimal;

public interface InvestStorageDAO {
    // Read
    InvestStorage findById(String inStId, int userId);
    List<InvestStorage> findByUserId(int userId);
    List<InvestStorage> findByRiskLevel(int riskLevel);
    List<InvestStorage> findAll();
    
    // Additional methods
    BigDecimal getTotalInvestValue(int userId);
    BigDecimal getTotalEsProfit(int userId);
    List<InvestStorage> getInvestmentsByRiskLevel(int userId, int riskLevel);
    BigDecimal getTotalInvestValueByRiskLevel(int userId, int riskLevel);
} 