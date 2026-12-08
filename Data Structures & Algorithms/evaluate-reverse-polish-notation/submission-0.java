class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
     List<String> ls = Arrays.asList("+", "-", "*", "/");
      for(String token:tokens){
          if(!ls.contains(token)){
            int num=Integer.parseInt(token);
            st.push(num);
          }else{
            int b = st.pop();
int a = st.pop();

int result = 0;

switch (token) {
    case "+":
        result = a + b;
        break;

    case "-":
        result = a - b;
        break;

    case "*":
        result = a * b;
        break;

    case "/":
        result = a / b;
        break;
}

st.push(result);
          }
      }
      return st.pop();
    }
}
