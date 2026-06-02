import com.music.system.controller.*;
import com.music.system.entity.Music;
import com.music.system.entity.User;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        UserController userCtl=new UserController();
        MusicController musicCtl=new MusicController();
        FavoriteController favCtl=new FavoriteController();
        PlayRecordController recordCtl=new PlayRecordController();
        RecommendController recCtl=new RecommendController();

        System.out.println("===== 音乐推荐系统 =====");
        System.out.print("用户名：");
        String username=sc.next();
        System.out.print("密码：");
        String password=sc.next();

        User user=userCtl.login(username,password);
        if(user==null){
            System.out.println("登录失败");
            return;
        }
        System.out.println("登录成功，欢迎："+user.getUsername());

        while(true){
            System.out.println("\n===== 主菜单 =====");
            System.out.println("1. 浏览歌曲");
            System.out.println("2. 播放歌曲（记记录）");
            System.out.println("3. 收藏/取消收藏");
            System.out.println("4. 我的收藏");
            System.out.println("5. 热门推荐");
            System.out.println("6. 个性化推荐");
            System.out.println("0. 退出");
            System.out.print("请选择：");
            int choice=sc.nextInt();

            if(choice==1){
                List<Music> list=musicCtl.showAllMusic();
                for(Music m:list){
                    System.out.println(m.getMusicId()+" | "+m.getMusicName()+" | "+m.getSinger());
                }
            }else if(choice==2){
                System.out.print("输入歌曲ID：");
                int mid=sc.nextInt();
                recordCtl.play(user.getUserId(),mid);
                System.out.println("播放成功，已记录");
            }else if(choice==3){
                System.out.print("输入歌曲ID：");
                int mid=sc.nextInt();
                if(favCtl.myFav(user.getUserId()).stream().anyMatch(m->m.getMusicId()==mid)){
                    favCtl.remove(user.getUserId(),mid);
                    System.out.println("已取消收藏");
                }else{
                    favCtl.add(user.getUserId(),mid);
                    System.out.println("收藏成功");
                }
            }else if(choice==4){
                List<Music> list=favCtl.myFav(user.getUserId());
                for(Music m:list){
                    System.out.println(m.getMusicId()+" | "+m.getMusicName());
                }
            }else if(choice==5){
                List<Music> list=recCtl.hot();
                System.out.println("===== 热门推荐 =====");
                for(Music m:list){
                    System.out.println(m.getMusicId()+" | "+m.getMusicName());
                }
            }else if(choice==6){
                List<Music> list=recCtl.personal(user.getUserId());
                System.out.println("===== 个性化推荐 =====");
                for(Music m:list){
                    System.out.println(m.getMusicId()+" | "+m.getMusicName());
                }
            }else if(choice==0){
                System.out.println("退出系统");
                break;
            }else{
                System.out.println("输入错误");
            }
        }
    }
}