package com.lxc.viewpagerlearn;

import android.graphics.Color;
import android.graphics.Matrix;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.PagerTabStrip;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ViewPager vpager_four;
    private ImageView img_cursor;
    private PagerTabStrip pagerTabStrip;
    private int offset = 0;//移动条图片的偏移量
    private int currIndex = 0;//当前页面的编号
    private int bmpWidth;// 移动条图片的长度
    private int one = 0; //移动条滑动一页的距离
    private int two = 0; //滑动条移动两页的距离
    private ArrayList<View> viewLists;
    private TextView tvOne, tvTwo, tvThree;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupViewPager();
    }

    private void initViews() {
        vpager_four = findViewById(R.id.vpager_four);
        tvOne = findViewById(R.id.tv_one);
        tvTwo = findViewById(R.id.tv_two);
        tvThree = findViewById(R.id.tv_three);
        tvOne.setOnClickListener(v -> {
            tvOneClick();
        });
        tvTwo.setOnClickListener(v -> {
            tvTwoClick();
        });
        tvThree.setOnClickListener(v -> {
            tvThreeClick();
        });
        img_cursor = findViewById(R.id.img_cursor);
//        pagerTabStrip = findViewById(R.id.pagerTabStrip);
    }

    private void tvThreeClick() {
        vpager_four.setCurrentItem(2);
    }

    private void tvTwoClick() {
        vpager_four.setCurrentItem(1);
    }

    private void tvOneClick() {
        vpager_four.setCurrentItem(0);
    }

    private void setupViewPager() {
        viewLists = new ArrayList<>();
        LayoutInflater inflater = getLayoutInflater();
        View view1 = inflater.inflate(R.layout.view_one, null);
        View view2 = inflater.inflate(R.layout.view_two, null);
        View view3 = inflater.inflate(R.layout.view_three, null);
        viewLists.add(view1);
        viewLists.add(view2);
        viewLists.add(view3);

        MyPagerAdapter adapter = new MyPagerAdapter(viewLists);
        vpager_four.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                Animation animation = null;
                switch (position) {
                    case 0:
                        if(currIndex==1){
                            animation = new TranslateAnimation(one,0,0,0);
                        }else if(currIndex==2){
                            animation = new TranslateAnimation(two,0,0,0);
                        }
                        break;
                    case 1:
                        if (currIndex == 0) {
                            animation = new TranslateAnimation(0, one, 0, 0);
                        } else if (currIndex == 2) {
                            animation = new TranslateAnimation(two, one, 0, 0);
                        }
                        break;
                    case 2:
                        if (currIndex == 0) {
                            animation = new TranslateAnimation(0, two, 0, 0);
                        } else if (currIndex == 1) {
                            animation = new TranslateAnimation(one, two, 0, 0);
                        }
                        break;
                    default:break;
                }
                currIndex = position;
                animation.setFillAfter(true);// true表示图片停在动画结束位置
                animation.setDuration(300); //设置动画时间为300毫秒
                img_cursor.startAnimation(animation);//开始动画
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        vpager_four.setAdapter(adapter);
        vpager_four.setCurrentItem(0);

        int bmpWidth = img_cursor.getDrawable().getIntrinsicWidth();
        DisplayMetrics dm = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(dm);
        int screenW = dm.widthPixels;// 获取分辨率宽度
        offset = (screenW / 3 - bmpWidth) / 2;
        one = bmpWidth + offset * 2;
        two = one * 2;
        Matrix matrix = new Matrix();
        matrix.postTranslate(offset, 0);
        img_cursor.setImageMatrix(matrix);
    }
}
