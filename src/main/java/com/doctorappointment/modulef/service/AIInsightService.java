package com.doctorappointment.modulef.service;

import java.util.List;

public interface AIInsightService {
    List<String> generateInsights(String inputText, String insightType);
}