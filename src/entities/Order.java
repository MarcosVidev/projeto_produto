package entities;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import enums.OrderStatus;
import entities.OrderItem;

public class Order {
    private Date moment;
    private OrderStatus level;
    private List<OrderItem> itens = new ArrayList<>();
    OrderItem orderItem = new OrderItem();

    public Order() {
    }
    public Order(Date moment, OrderStatus level, List<OrderItem> itens) {
        this.moment = moment;
        this.level = level;
        this.itens = itens;
    }
    public List<OrderItem> getItens() {
        return itens;
    }
    public Date getMoment() {
        return moment;
    }
    public void setMoment(Date moment) {
        this.moment = moment;
    }
    public OrderStatus getLevel() {
        return level;
    }
    public void setLevel(OrderStatus level) {
        this.level = level;
    }
    public void addItem(OrderItem item){
        itens.add(item);
    }
    public void removeItem(OrderItem item){
        itens.remove(item);
    }
    public Double total(){
        Double sum = orderItem.subTotal();
        return sum += sum;
    }

}
