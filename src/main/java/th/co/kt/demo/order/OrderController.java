package th.co.kt.demo.order;

import org.springframework.web.bind.annotation.*;
import th.co.kt.demo.order.dto.PlaceOrderRequest;

@RestController()
@RequestMapping("/order")
public class OrderController {

    @GetMapping
    public String placeOrder(@RequestBody PlaceOrderRequest request){
        return  "Success";
    }

}
