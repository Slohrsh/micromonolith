package com.example.monolith.order.infra;

import com.example.order.api.OrderApi;
import com.example.order.model.Order;
import com.example.order.usecase.CreateOrderUseCase;
import com.example.order.usecase.GetOrderUseCase;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RestOrderResource implements OrderApi {

    @Inject
    CreateOrderUseCase createOrderUseCase;

    @Inject
    GetOrderUseCase getOrderUseCase;

    @POST
    @Override
    public Order createOrder(CreateOrderRequest request) {
        return createOrderUseCase.createOrder(request.productId, request.quantity);
    }

    @GET
    @Override
    public List<Order> getAllOrders() {
        return getOrderUseCase.getAllOrders();
    }

    @GET
    @Path("/{id}")
    @Override
    public Order getOrder(@PathParam("id") String id) {
        return getOrderUseCase.getOrder(id)
                .orElseThrow(() -> new NotFoundException("Order not found: " + id));
    }
}
