// package CoreConcept.ExceptionHandling;

// public class EHtypes {
    
// }
// // Try Catch
// try{
//     int result = 10/0;
//     System.out.println(result);
// } catch(arithmeticexception e){
//     System.out.println("cannot divide by zero");    
// }
// System.out.println("program active");

// //mutiple catch blocks and catch folder
// //a tryu bloack can have multiple catch block , java select the first compatible catch block put spoecific exception types before general parents types otherwise the later catch can become unreachable
// class try{
//     int value [10, 20];
//     System.out.println(value(5));
// } catch(ArrayIndexOutofBoundException e){
//     System.out.println("Invalid array exception");
// } catch(exception e){
//     System.out.println("other pronblems");
// }

// //finally
// // a dfinally block run after trycatch processing in normal control flow weather an exception orccured or not it is xommonly used for clean up for modern resource handlinfg