package Stacks;

import java.util.Stack;
public class PushAtBottom {
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        int ele= 50;
        System.out.println(st);
        pushAtbottom(st,ele);
        System.out.println("After adding the element in the stack .");
        System.out.println(st);

    }

    private static void pushAtbottom(Stack<Integer> st, int ele) {
        if(st.size()==0){
            st.push(ele);
            return;
        }
        int top= st.pop();
        pushAtbottom(st,ele);
        st.push(top);

    }
}
