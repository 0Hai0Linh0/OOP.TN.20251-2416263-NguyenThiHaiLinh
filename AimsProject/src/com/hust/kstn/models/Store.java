package com.hust.kstn.models;
public class Store {
    private static int MAX_ITEMS =100;
    private int countItem=0;
    public DigitalVideoDisc []itemInStore=new DigitalVideoDisc[MAX_ITEMS];
    	public void addDVD(DigitalVideoDisc disc) {
        if (countItem<MAX_ITEMS) {
            itemInStore[countItem]=disc.getInFo();
            itemInStore[countItem].setAddress(countItem);
            countItem++;
            System.out.println("The disc has been added sucessfully");
        }
        else {
            System.out.println("The store is almost full");
        }
	}
    public void removeDVD(DigitalVideoDisc disc) {
		if (countItem>0) {
			int d=disc.getAddress();
            disc.setAddress(9999);
            if (d==9999){
                System.out.println("The disc can't be found");
            }
            else{
                for (int i=d; i<countItem-1; i++) {
                    itemInStore[i]=itemInStore[i+1].getInFo();
                }
                countItem--;
                System.out.println("The disc has been removed sucessfully");
            }
		}
		else {
			System.out.println("The store is empty");
		}
	}
    public void showStore(){
        if (countItem==0){
			System.out.println("Store is empty");
		}
		else{
			System.out.println("Total items:"+countItem);		
			for (int i=0;i<countItem;i++) {
				System.out.println(itemInStore[i].toString());
			}
		}
    }
}
