package th.co.kt.demo.order.dto;

import java.util.List;

public class PlaceOrderRequest {

    public String userName;

    public List<String> item;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<String> getItem() {
        return item;
    }

    public void setItem(List<String> item) {
        this.item = item;
    }
}
