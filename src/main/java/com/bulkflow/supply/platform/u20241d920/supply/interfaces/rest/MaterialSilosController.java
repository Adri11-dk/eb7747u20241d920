package com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest;

import com.bulkflow.supply.platform.u20241d920.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u20241d920.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources.MaterialSiloResource;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.transform.MaterialSiloResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/material-silos", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Material Silos", description = "Material Silo query endpoint")
public class MaterialSilosController {
    private final MaterialSiloQueryService queryService;

    @GetMapping
    @Operation(summary = "Get all material silos")
    @ApiResponse(responseCode = "200", description = "Material silos")
    public ResponseEntity<List<MaterialSiloResource>> getAllMaterialSilos() {
        var list = queryService.handle(new GetAllMaterialSilosQuery()).stream()
                .map(MaterialSiloResourceFromEntityAssembler::toResourceFromEntity).toList();
        return ResponseEntity.ok(list);
    }
}
