package service;

import java.util.ArrayList;
import product.Product;
import product.GeneralProduct;
import product.RestrictedProduct;

import cart.Cart;

import discount.DiscountPolicy;
import discount.NoDiscount;
import discount.PercentDiscount;

import payment.PaymentMethod;
import payment.CardServer;
import payment.CardPayment;
import payment.CashPayment;

import sale.SaleRecord;

public class PosService{

    private ArrayList<Product>products;
    private Cart cart;
    private DiscountPolicy discountPolicy;
    private CardServer cardServer;
    private ArrayList<SaleRecord> saleRecords;

    public PosService(){
        this.products=new ArrayList<>();
        this.cart=new Cart();
        this.discountPolicy=new NoDiscount();
        this.cardServer=new CardServer();
        this.saleRecords=new ArrayList<>();
    }

    public void registerProduct(Product product){
        products.add(product);
    }

    public ArrayList<Product> getProducts(){
        return products;
    }

    public Product findProduct(String barcode){
        for(int i=0;i<products.size();i++){
            if(products.get(i).getBarcode().equals(barcode)){
                return products.get(i);
            }
        }
        return null;
    }

    public void addToCart(String barcode){
        if(findProduct(barcode)==)

    }

    public void removeFromCart(String barcode){

    }

    public Cart getCart(){


    }

    public void clearCart(){


    }
}