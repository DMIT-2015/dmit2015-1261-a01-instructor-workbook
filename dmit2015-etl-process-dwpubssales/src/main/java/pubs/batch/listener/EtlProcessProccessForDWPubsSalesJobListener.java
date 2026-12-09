package pubs.batch.listener;

import common.ejb.EmailSessionBean;
import jakarta.batch.api.listener.JobListener;
import jakarta.batch.runtime.context.JobContext;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.logging.Level;
import java.util.logging.Logger;

@Named
@Dependent
public class EtlProcessProccessForDWPubsSalesJobListener implements JobListener {

    @Inject
    private JobContext jobContext;

    private long startTime;

    @Inject
    private Logger logger;

    @PersistenceContext
    private EntityManager entityManager;

    @Inject
    private EmailSessionBean emailSessionBean;

    @Override
    public void beforeJob() throws Exception {
        logger.log(Level.INFO, "[{0}] beforeJob", jobContext.getJobName());
        startTime = System.currentTimeMillis();
//        entityManager.createNativeQuery("DELETE FROM [DWPubsSales].[dbo].[FactSales]").executeUpdate();
    }

    @Override
    public void afterJob() throws Exception {
        logger.log(Level.INFO, "[{0}] afterJob", jobContext.getJobName());
        long endTime = System.currentTimeMillis();
        long durationMilliseconds = (endTime - startTime);
        logger.log(Level.INFO, "{0} completed in {1}ms",
                new Object[]{ jobContext.getJobName(), durationMilliseconds });

    }
}
