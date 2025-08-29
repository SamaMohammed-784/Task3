package Task1;

public class phoneBook {
    String[] name;
    String[] phone;
    int PhoneBookSize;
    int current;

    public void setSize(int x) {
        PhoneBookSize = x;
        name = new String[x];
        phone = new String[x];
    }



//    public void coptBd(phoneBook a){};




    public boolean addEntry(String news,String newp){
        if (current<PhoneBookSize){
            name [current] = news ;
            phone [current] = newp  ;
            current ++;

            return true;
        }
        else {
            return false;}
    }

    public boolean displayEntryAtIndex(int index){
        if (index < PhoneBookSize && index >= 0){
            System.out.printf("the name of index %d is : %s\nthe phone of index %d is : %s \n",index,name[index],index,phone[index]);
            return true;}
        else return false;

    }
    //    public void displayEntryAtIndeces(int []){};
    public void displayAll() {

        for (int i =0;i<PhoneBookSize;i++){
            System.out.printf("name  %d is : %s\nphone %d is : %s \n",i+1,name[i],i+1,phone[i]);
        }

    }
    public int findByName(String nam){
        for (int i = 0;i<PhoneBookSize;i++){
            if (nam.equals(name[i])){
                System.out.println("the name you search about it is found.\n");
                return 1;}
        }
        System.out.println("the name you search about it is not found.\n");
        return 0;
    }

    public String findByPhone(String phon){
        for (int i = 0;i<PhoneBookSize;i++){
            if (phon.equals(phone[i])){
                System.out.println("the phone you search about it is found.\n");
                return "true";}
        }
        System.out.println("the phone you search about it is not found.\n");
        return "false";

    }}
//    public boolean upDateNameAt(String l,int m){return;};
//    public boolean upDatePhoneAt(String q,int r){return;};