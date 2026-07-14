package com.emanuel.investing.bonds_assistant.controllers;

import com.emanuel.investing.bonds_assistant.config.BondsProperties;
import com.emanuel.investing.bonds_assistant.constants.BondsConstants;
import com.emanuel.investing.bonds_assistant.dtos.BondDTO;
import com.emanuel.investing.bonds_assistant.dtos.BondViewDTO;
import com.emanuel.investing.bonds_assistant.dtos.ErrorResponseDTO;
import com.emanuel.investing.bonds_assistant.dtos.ResponseDTO;
import com.emanuel.investing.bonds_assistant.services.IBondsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Validated
@RefreshScope
@RestController
@RequestMapping(value = "/bonds", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(
        name = "Bonds",
        description = "Create, retrieve, update, patch, and soft-delete bond instruments with validated pricing and yield views."
)
public class BondsController {

    private final IBondsService iBondsService;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    private Environment environment;

    @Autowired
    private BondsProperties bondsProperties;

    public BondsController(IBondsService iBondsService) {
        this.iBondsService = iBondsService;
    }

    @Operation(
            summary = "Create a bond",
            description = "Registers a new bond after validating business fields and financial consistency rules."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Bond created successfully",
                    content = @Content(schema = @Schema(implementation = ResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid bond payload",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createBonds(@RequestBody BondDTO bond) {
        iBondsService.createBond(bond);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDTO(
                        BondsConstants.STATUS_CREATED,
                        BondsConstants.MESSAGE_CREATED
                ));
    }

    @Operation(
            summary = "List bonds",
            description = "Returns all active bonds enriched with computed pricing and yield metrics."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Bonds returned successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = BondViewDTO.class)))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @GetMapping("/all")
    public ResponseEntity<List<BondViewDTO>> getAllBonds() {
        List<BondViewDTO> bonds = iBondsService.getAllBonds();

        return ResponseEntity.ok(bonds);
    }

    @Operation(
            summary = "Get bond by name",
            description = "Returns one bond by business key, including computed financial view values."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Bond found",
                    content = @Content(schema = @Schema(implementation = BondViewDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Bond not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @GetMapping("/{bondName}")
    public ResponseEntity<BondViewDTO> getBond(@PathVariable String bondName) {
        BondViewDTO bondViewDTO = iBondsService.getBond(bondName);

        return ResponseEntity.ok(bondViewDTO);
    }

    @Operation(
            summary = "Update a bond",
            description = "Replaces bond data for a specific bondName using full validated input."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Bond updated successfully",
                    content = @Content(schema = @Schema(implementation = ResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid bond payload",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Bond not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @PutMapping("/update/{bondName}")
    public ResponseEntity<ResponseDTO> updateBond(@PathVariable String bondName,
                                                  @RequestBody BondDTO bondDTO) {
        iBondsService.updateBond(bondName, bondDTO);

        return ResponseEntity.ok(
                new ResponseDTO(
                        BondsConstants.STATUS_UPDATED,
                        BondsConstants.MESSAGE_UPDATED
                )
        );
    }

    @Operation(
            summary = "Patch clean price",
            description = "Updates only the clean price and recalculates dependent backend financial values."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Bond price updated successfully",
                    content = @Content(schema = @Schema(implementation = ResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid price value",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Bond not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @PatchMapping("/{bondName}/price")
    public ResponseEntity<ResponseDTO> updateBondPrice(@PathVariable String bondName,
                                                       @RequestBody BigDecimal price) {
        iBondsService.patchBondPrice(bondName, price);

        return ResponseEntity.ok(
                new ResponseDTO(
                        BondsConstants.STATUS_PATCH,
                        BondsConstants.MESSAGE_PATCH
                )
        );
    }

    @Operation(
            summary = "Delete a bond",
            description = "Soft-deletes a bond by marking it inactive while keeping historical record integrity."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Bond deleted successfully",
                    content = @Content(schema = @Schema(implementation = ResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Bond not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @DeleteMapping("/{bondName}")
    public ResponseEntity<ResponseDTO> deleteBond(@PathVariable String bondName) {
        iBondsService.deleteBond(bondName);

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ResponseDTO(
                        BondsConstants.STATUS_DELETE,
                        BondsConstants.MESSAGE_DELETE
                ));
    }

    @Operation(
            summary = "Get build information",
            description = "Returns the currently deployed API build version for operational verification."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Build version returned successfully",
                    content = @Content(schema = @Schema(type = "string", example = "Bonds Assistant API - Build version: 1.0.0"))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @GetMapping("/build-info")
    public ResponseEntity<String> getBuildVersion() {
        return ResponseEntity.ok(
                        "Bonds Assistant API - Build version: " + buildVersion
        );
    }

    @Operation(
            summary = "Get full bonds configuration",
            description = "Returns the complete bonds configuration loaded from application properties, including defaults, settlement rules, limits, and supported values."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Full bonds configuration returned successfully",
                    content = @Content(schema = @Schema(implementation = BondsProperties.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @GetMapping("/config")
    public ResponseEntity<BondsProperties> getBondsConfig() {
        return ResponseEntity.ok(bondsProperties);
    }

    @Operation(
            summary = "Get Java runtime version",
            description = "Returns the Java runtime version currently used by this running API instance."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Java version returned successfully",
                    content = @Content(schema = @Schema(type = "string", example = "Java version: 17.0.12"))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
            )
    })
    @GetMapping("/java-version")
    public ResponseEntity<String> getJavaVersion() {
        String javaVersion = environment.getProperty("java.version", "unknown");
        return ResponseEntity.ok("Java version: " + javaVersion);
    }


}
