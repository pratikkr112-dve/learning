package uberEatsTrain.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {

    private String orderId;

    private String userId;

    private String restaurantId;

    private String deliveryPartnerId;

    private Double totalAmount;

}
