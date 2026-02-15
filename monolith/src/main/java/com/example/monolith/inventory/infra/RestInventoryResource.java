package com.example.monolith.inventory.infra;

import com.example.inventory.api.InventoryApi;
import com.example.inventory.model.InventoryItem;
import com.example.inventory.usecase.GetStockUseCase;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/inventory")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RestInventoryResource implements InventoryApi {

    @Inject
    GetStockUseCase getStockUseCase;

    @GET
    @Override
    public List<InventoryItem> getAllStock() {
        return getStockUseCase.getAllStock();
    }
}
