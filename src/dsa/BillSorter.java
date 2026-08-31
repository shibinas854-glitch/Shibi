package dsa;

import model.Bill;
import java.util.*;

public class BillSorter {
    // Merge sort demonstrates DSA and runs in O(n log n).
    public static void sortByAmount(List<Bill> bills, boolean ascending){
        if(bills.size()<2)return;
        mergeSort(bills,0,bills.size()-1,ascending);
    }
    private static void mergeSort(List<Bill>a,int l,int r,boolean asc){
        if(l>=r)return; int m=(l+r)/2; mergeSort(a,l,m,asc);mergeSort(a,m+1,r,asc);merge(a,l,m,r,asc);
    }
    private static void merge(List<Bill>a,int l,int m,int r,boolean asc){
        List<Bill> t=new ArrayList<>();int i=l,j=m+1;
        while(i<=m&&j<=r){int cmp=a.get(i).getAmount().compareTo(a.get(j).getAmount());if((asc&&cmp<=0)||(!asc&&cmp>=0))t.add(a.get(i++));else t.add(a.get(j++));}
        while(i<=m)t.add(a.get(i++));while(j<=r)t.add(a.get(j++));
        for(int k=0;k<t.size();k++)a.set(l+k,t.get(k));
    }
    public static void sortByDate(List<Bill> bills, boolean newestFirst){
        bills.sort((a,b)->newestFirst?b.getBillDate().compareTo(a.getBillDate()):a.getBillDate().compareTo(b.getBillDate()));
    }
}
