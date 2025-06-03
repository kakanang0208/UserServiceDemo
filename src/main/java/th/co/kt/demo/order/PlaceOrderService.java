package th.co.kt.demo.order;

import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Service;
import th.co.kt.demo.exception.OrderException;
import th.co.kt.demo.order.dto.PlaceOrderRequest;

@Service
public class PlaceOrderService {

    public String placeOrder(PlaceOrderRequest request) throws OrderException {
        // validate request

        // TODO: validate username in database
        if (StringUtils.isEmpty(request.getUserName())) {
            throw OrderException.invalidUsername();
        }

        // TODO: verify user active status in database
        boolean isActive = false;
        if (!isActive) {
            throw OrderException.inactiveUsername();
        }

        return "Order placed successfully";
    }

}
