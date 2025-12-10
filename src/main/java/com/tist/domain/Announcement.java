package com.tist.domain;

import com.tist.annotation.Logable;
import com.tist.domain.enum_package.AnnouncementType;
import com.tist.domain.enum_package.LogableOperation;
import com.tist.domain.enum_package.MonthType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

import org.owasp.html.PolicyFactory;
import org.owasp.html.Sanitizers;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "tist_announcement")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class Announcement extends AbstractEntity {

        private static final long serialVersionUID = 1L;

        /** 發布人（單位） */
        @Column(name = "publisher_", length = 64)
        private String publisher;

        /** 標題 */
        @Column(name = "title_")
        private String title;

        /** 發布日期 */
        @Column(name = "date_")
        private LocalDate date;

        /** 類型 */
        @Column(name = "home_type_")
        private Boolean homeType;

        @Column(name = "admin_type_")
        private Boolean adminType;

        /** 結束日期 */
        @Column(name = "effective_end_date_")
        private LocalDate effectiveEndDate;

        /** 內容 */
        @Column(name = "content_", length = 4000)
        private String content;

        /** 附件 */
        @ManyToOne(cascade = CascadeType.ALL)
        @JoinColumn(name = "file_id_", foreignKey = @ForeignKey(name = "fk_file_single_file"))
        private FileAttach file;

        @Transient
        public String getContentHtml() {
            PolicyFactory policy = Sanitizers.FORMATTING.and(Sanitizers.BLOCKS);
            String safe = policy.sanitize(this.getContent());
            return safe;
        }
}
