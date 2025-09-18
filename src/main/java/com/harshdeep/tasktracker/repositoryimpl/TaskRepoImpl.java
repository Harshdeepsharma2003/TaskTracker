package com.harshdeep.tasktracker.repositoryimpl;

import com.harshdeep.tasktracker.entity.Task;
import com.harshdeep.tasktracker.repository.TaskRepo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskRepoImpl implements TaskRepo {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void saveTask(Task task) {
        Session session = sessionFactory.getCurrentSession();
        session.saveOrUpdate(task);
        System.out.println("Saved task: " + task.getId());

    }

    @Override
    public List<Task> getTasks() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Task", Task.class).list();
    }

    @Override
    public Task getTask(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Task.class, id);
    }

    @Override
    public void deleteTask(int id) {
        Session session = sessionFactory.getCurrentSession();
        Task task = session.get(Task.class, id);
        if (task != null) {
            session.delete(task);
        }
    }

}
