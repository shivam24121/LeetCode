class Solution {

    int[] parent;
    int[] size;

    public void dsu(int n){

        parent=new int[n];
        size=new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
    }
    public int find(int u){
        if(u!=parent[u]){
            parent[u]=find(parent[u]);
        }
        return parent[u];
    }
    public void union(int u,int v){

        u=find(u);
        v=find(v);

        if(u==v){
            return;
        }
        if(size[u]>=size[v]){
            parent[v]=u;
            size[u]+=size[v];
        }
        else{
            parent[u]=v;
            size[v]+=size[u];
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        
        int sz=requests.length;
        boolean[] res=new boolean[sz];

        dsu(n);
        int i=0;

        for(int[] e:requests){

            int u=e[0];
            int v=e[1];

            int parU=find(u);
            int parV=find(v);

            boolean fl=true;

            if(parU!=parV){

                for(int[] f:restrictions){

                    int uu=find(f[0]);
                    int vv=find(f[1]);

                    if((parU==uu && parV==vv) || (parU==vv && parV==uu)){
                        fl=false;
                    }
                }
            }
            res[i++]=fl;
            if(fl){
                union(u,v);
            }
        }
        return res;
    }
}
