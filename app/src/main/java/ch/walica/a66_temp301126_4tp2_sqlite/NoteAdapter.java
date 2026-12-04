package ch.walica.a66_temp301126_4tp2_sqlite;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import ch.walica.a66_temp301126_4tp2_sqlite.model.Note;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder>{

    private List<Note> notes;
    private OnNoteClickListener onNoteClickListener;

    public NoteAdapter(List<Note> notes, OnNoteClickListener onNoteClickListener) {
        this.notes = notes;
        this.onNoteClickListener = onNoteClickListener;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.note_item, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        holder.bind(notes.get(position));
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    class NoteViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{

        TextView tvContent, tvDate;
        ImageView ivDelete, ivEdit;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvContent = itemView.findViewById(R.id.tvContent);
            tvDate = itemView.findViewById(R.id.tvDate);
            ivDelete = itemView.findViewById(R.id.ivDelete);
            ivEdit = itemView.findViewById(R.id.ivEdit);

            ivEdit.setOnClickListener(this);
            ivDelete.setOnClickListener(this);
        }

        public void bind(Note note) {
            tvContent.setText(note.getContent());
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy");
            Date date = new Date(note.getCreateDate() * 1000);
            tvDate.setText(sdf.format(date));
        }

        @Override
        public void onClick(View view) {
            if(getAbsoluteAdapterPosition() != RecyclerView.NO_POSITION) {
                onNoteClickListener.onNoteClick(getAbsoluteAdapterPosition(), view);
            }
        }
    }
}
