package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {

    private int basePrice;
    private byte discount ;

    public DiscountedProduct (String name, int price, byte discount ) {

        //this.name=name;
        super (name);

        if (price <= 0 ) {
            throw new IllegalArgumentException("Цена должна быть больше 0!");
        }

        if ( discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Скидка должна быть в диапазоне от 0% до 100% !");

        }
        this.basePrice=price;
        this.discount  = discount;
    }

    @Override
    public int getPrice () { return (this.basePrice - (this.basePrice * discount  / 100)); }

    @Override
    public boolean isSpecial () {return true;}

    @Override
    public String toString() {
        return (  super.name + ": " +  this.getPrice() + " руб. " + "(" + discount + "%)") ;
    }
}
