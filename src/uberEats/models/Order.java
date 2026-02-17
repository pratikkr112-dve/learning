package uberEats.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Order {

    private String orderId;

    private AddressType addressType;

    String pnr;

    private String stationCode;

    public String userId;

    String paymentId;

    String restarauntId;

    List<FoodItem> foodItemList;

    Double totalPrice;
    Long latitude;
    Long longitude;

    OrderStatus status;

    private PaymentStatus paymentStatus;

}
