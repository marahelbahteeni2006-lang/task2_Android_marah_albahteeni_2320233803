package com.example.courseslistapp;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private final List<Course> courseList;

    public CourseAdapter(List<Course> courseList) {
        this.courseList = courseList;
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        public final ImageView courseImage;
        public final TextView courseTitle;
        public final TextView courseCount;

        public CourseViewHolder(View view) {
            super(view);
            courseImage = view.findViewById(R.id.course_image);
            courseTitle = view.findViewById(R.id.course_title);
            courseCount = view.findViewById(R.id.course_count);
        }
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.course_item, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);
        holder.courseTitle.setText(course.getTitle());
        holder.courseCount.setText(course.getLessonsCount());

        // تحميل الصورة بأبعاد مصغّرة تناسب البطاقة لمنع استهلاك الذاكرة
        Bitmap smallBitmap = decodeSampledBitmap(
                holder.itemView.getResources(),
                course.getImageResourceId(),
                300,
                200
        );
        holder.courseImage.setImageBitmap(smallBitmap);
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    // دالة لتصغير حجم الصورة في الذاكرة قبل فك ضغطها
    private static Bitmap decodeSampledBitmap(Resources res, int resId, int reqWidth, int reqHeight) {
        final BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(res, resId, options);

        int height = options.outHeight;
        int width = options.outWidth;
        int inSampleSize = 1;

        if (height > reqHeight || width > reqWidth) {
            final int halfHeight = height / 2;
            final int halfWidth = width / 2;
            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }

        options.inJustDecodeBounds = false;
        options.inSampleSize = inSampleSize;
        return BitmapFactory.decodeResource(res, resId, options);
    }
}