package com.java.loan.client;

import com.java.loan.dto.client.ClientDTO;
import com.java.loan.dto.client.business.cpc.request.BusinessCPCDTO;
import com.java.loan.dto.client.business.isp.request.BusinessISPDTO;
import com.java.loan.dto.client.individual.request.IndividualClientRequestDTO;
import com.java.loan.dto.client.request.ClientRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;

import java.util.List;
import java.util.Map;

@FeignClient(
        name = "client-service",
        url = "${client-service.url}",
        path = "/api/v1/clients",
        configuration = ClientFeignConfig.class
)
public interface ClientServiceClient {

    @GetMapping("/individual/{clientId}")
    IndividualClientRequestDTO getIndividualClientProfileByClientId(@PathVariable("clientId") String clientId);

    @GetMapping("/business-isp/{clientId}")
    BusinessISPDTO getBusinessISPProfileByClientId(@PathVariable("clientId") String clientId);

    @GetMapping("/business-cpc/{clientId}")
    BusinessCPCDTO getBusinessCPCProfileByClientId(@PathVariable("clientId") String clientId);

    @GetMapping("/id-search")
    List<String> searchClientIds(@RequestParam("term") String term,
                                 @RequestParam("limit") int limit);

    @PostMapping("/batch/summary")
    Map<String, ClientSummary> getSummaries(@RequestBody List<String> clientIds);

    record ClientSummary(String clientId, String displayName, boolean active) {}

    @PostMapping
    ClientDTO createClient(@RequestBody ClientRequestDTO requestDTO);

    @GetMapping("/business-isp/{clientId}")
    ClientDTO getClientISP(@PathVariable String clientId);

    @GetMapping("/business-cpc/{clientId}")
    ClientDTO getClientCPC(@PathVariable String clientId);

    @GetMapping("/individual/{clientId}")
    ClientDTO getClientIndividual(@PathVariable String clientId);

}
