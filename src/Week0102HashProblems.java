import java.util.*;

public class Week0102HashProblems {

    // ---------------- Problem 1 ----------------
    static HashMap<String,Integer> users = new HashMap<>();
    static HashMap<String,Integer> attempts = new HashMap<>();

    public static boolean checkAvailability(String username){
        attempts.put(username,attempts.getOrDefault(username,0)+1);
        return !users.containsKey(username);
    }

    public static List<String> suggestAlternatives(String username){
        List<String> list = new ArrayList<>();

        for(int i=1;i<=3;i++)
            list.add(username+i);

        list.add(username.replace("_","."));

        return list;
    }

    public static String getMostAttempted(){
        String res="";
        int max=0;

        for(String key:attempts.keySet()){
            if(attempts.get(key)>max){
                max=attempts.get(key);
                res=key;
            }
        }

        return res+" ("+max+" attempts)";
    }

    // ---------------- Problem 2 ----------------
    static HashMap<String,Integer> stock = new HashMap<>();
    static LinkedList<Integer> waitingList = new LinkedList<>();

    public static String purchaseItem(String product,int userId){

        int count = stock.getOrDefault(product,0);

        if(count>0){
            stock.put(product,count-1);
            return "Success, remaining "+(count-1);
        }else{
            waitingList.add(userId);
            return "Added to waiting list position "+waitingList.size();
        }
    }

    // ---------------- Problem 3 ----------------
    static class DNSEntry{
        String ip;
        long expiry;

        DNSEntry(String ip,long ttl){
            this.ip=ip;
            this.expiry=System.currentTimeMillis()+ttl;
        }
    }

    static HashMap<String,DNSEntry> dnsCache = new HashMap<>();

    public static String resolveDomain(String domain){

        DNSEntry entry = dnsCache.get(domain);

        if(entry!=null && entry.expiry>System.currentTimeMillis())
            return "CACHE HIT "+entry.ip;

        String newIP="192.168.1."+new Random().nextInt(200);

        dnsCache.put(domain,new DNSEntry(newIP,5000));

        return "CACHE MISS "+newIP;
    }

    // ---------------- Problem 4 ----------------
    static HashMap<String,Set<String>> ngrams = new HashMap<>();

    public static void addDocument(String docId,String text){

        String[] words = text.split(" ");

        for(int i=0;i<words.length-4;i++){

            String gram=words[i]+" "+words[i+1]+" "+words[i+2]+" "+words[i+3]+" "+words[i+4];

            ngrams.putIfAbsent(gram,new HashSet<>());
            ngrams.get(gram).add(docId);
        }
    }

    // ---------------- Problem 5 ----------------
    static HashMap<String,Integer> pageViews = new HashMap<>();
    static HashMap<String,Set<String>> uniqueVisitors = new HashMap<>();

    public static void processEvent(String url,String user){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        uniqueVisitors.putIfAbsent(url,new HashSet<>());
        uniqueVisitors.get(url).add(user);
    }

    // ---------------- Problem 6 ----------------
    static class TokenBucket{
        int tokens=1000;
    }

    static HashMap<String,TokenBucket> clients = new HashMap<>();

    public static boolean checkRateLimit(String client){

        clients.putIfAbsent(client,new TokenBucket());

        TokenBucket bucket = clients.get(client);

        if(bucket.tokens>0){
            bucket.tokens--;
            return true;
        }

        return false;
    }

    // ---------------- Problem 7 ----------------
    static HashMap<String,Integer> queries = new HashMap<>();

    public static void addQuery(String q){
        queries.put(q,queries.getOrDefault(q,0)+1);
    }

    public static List<String> searchPrefix(String prefix){

        List<String> res = new ArrayList<>();

        for(String q:queries.keySet()){
            if(q.startsWith(prefix))
                res.add(q);
        }

        return res;
    }

    // ---------------- Problem 8 ----------------
    static String[] parkingTable = new String[500];

    public static int hash(String plate){
        return Math.abs(plate.hashCode())%500;
    }

    public static int parkCar(String plate){

        int index=hash(plate);

        while(parkingTable[index]!=null){
            index=(index+1)%500;
        }

        parkingTable[index]=plate;

        return index;
    }

    // ---------------- Problem 9 ----------------
    public static List<int[]> findTwoSum(int[] arr,int target){

        HashMap<Integer,Integer> map = new HashMap<>();

        List<int[]> res = new ArrayList<>();

        for(int i=0;i<arr.length;i++){

            int comp = target-arr[i];

            if(map.containsKey(comp))
                res.add(new int[]{map.get(comp),i});

            map.put(arr[i],i);
        }

        return res;
    }

    // ---------------- Problem 10 ----------------
    static LinkedHashMap<String,String> L1 =
            new LinkedHashMap<>(10000,0.75f,true);

    static HashMap<String,String> L2 = new HashMap<>();

    static HashMap<String,String> database = new HashMap<>();

    public static String getVideo(String id){

        if(L1.containsKey(id))
            return "L1 HIT";

        if(L2.containsKey(id)){
            L1.put(id,L2.get(id));
            return "L2 HIT";
        }

        if(database.containsKey(id)){
            L2.put(id,database.get(id));
            return "DB HIT";
        }

        return "NOT FOUND";
    }

    // ---------------- Main Method ----------------
    public static void main(String[] args) {

        users.put("john_doe",1);
        users.put("admin",2);

        stock.put("IPHONE15",5);

        System.out.println(checkAvailability("john_doe"));
        System.out.println(checkAvailability("jane_smith"));

        System.out.println(suggestAlternatives("john_doe"));

        System.out.println(getMostAttempted());

        System.out.println(purchaseItem("IPHONE15",101));

        System.out.println(resolveDomain("google.com"));

        addQuery("java hashmap");
        addQuery("java tutorial");

        System.out.println(searchPrefix("java"));

        System.out.println(parkCar("TN01AB1234"));

        int arr[]={2,7,11,15};
        System.out.println(findTwoSum(arr,9).size());
    }
}
