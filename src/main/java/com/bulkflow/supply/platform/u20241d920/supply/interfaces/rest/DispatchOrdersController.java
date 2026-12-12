package com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest;

import com.bulkflow.supply.platform.u20241d920.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.bulkflow.supply.platform.u20241d920.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.resources.DispatchOrderResource;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.transform.CreateDispatchOrderCommandFromResourceAssembler;
import com.bulkflow.supply.platform.u20241d920.supply.interfaces.rest.transform.DispatchOrderResourceFromEntityAssembler;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/dispatch-orders", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Dispatch Orders", description = "Dispatch Order endpoint")
public class DispatchOrdersController {
    private final DispatchOrderCommandService commandService;

    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @Operation(summary = "Create dispatch order")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Created", content = @Content(schema = @Schema(implementation = DispatchOrderResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Material silo not found"),
            @ApiResponse(responseCode = "409", description = "Unavailable or concurrency conflict"),
            @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient quantity")
    })
    public ResponseEntity<?> createDispatchOrder(@RequestBody CreateDispatchOrderResource resource) {
        var cmd = CreateDispatchOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = commandService.handle(cmd);
        return ResponseEntityAssembler.toResponse(result, DispatchOrderResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }
}
