package com.synthea.api.projetoIpog.mcp;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/mcp")
public class McpServerController {

    private final McpSchemaService mcpSchemaService;

    public McpServerController(McpSchemaService mcpSchemaService) {
        this.mcpSchemaService = mcpSchemaService;
    }

    // Listar ferramentas disponíveis para os agentes de IA
    @GetMapping("/tools")
    public Map<String, Object> listTools() {
        return Map.of(
                "tools", List.of(
                        Map.of(
                                "name", "get_patient_clinical_history",
                                "description", "Busca o histórico desnormalizado completo de um paciente usando o UUID PATIENT.",
                                "inputSchema", Map.of(
                                        "type", "object",
                                        "properties", Map.of(
                                                "patientId", Map.of("type", "string", "description", "UUID válido do paciente")
                                        ),
                                        "required", List.of("patientId")
                                )
                        ),
                        Map.of(
                                "name", "analyze_financial_impact",
                                "description", "Retorna estatísticas de gastos acumulados em saúde (HEALTHCARE_EXPENSES) e cobertura de planos.",
                                "inputSchema", Map.of("type", "object", "properties", Map.of())
                        )
                )
        );
    }

    // Endpoint de execução invocado pela IA
    @PostMapping("/tools/call")
    public Map<String, Object> callTool(@RequestBody Map<String, Object> request) {
        String toolName = (String) request.get("name");
        Map<String, Object> arguments = (Map<String, Object>) request.get("arguments");

        switch (toolName) {
            case "get_patient_clinical_history":
                String patientId = (String) arguments.get("patientId");
                return mcpSchemaService.getPatientHistoryContent(patientId);

            case "analyze_financial_impact":
                return mcpSchemaService.getFinancialSummary();

            default:
                throw new IllegalArgumentException("Ferramenta MCP não encontrada: " + toolName);
        }
    }
}