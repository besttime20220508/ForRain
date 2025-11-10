//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.tist.service.impl;

import com.tist.config.FileAttachConfig;
import com.tist.domain.FileAttach;
import com.tist.domain.FileAttachable;
import com.tist.file.naming.FilenameStrategy;
import com.tist.file.naming.MonthlyFilename;
import com.tist.file.naming.SimpleFilename;
import com.tist.repository.GenericFileAttachRepository;
import com.tist.service.GenericFileAttachService;
import com.tist.util.UrlUtils;
import lombok.Setter;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.*;

public abstract class GenericFileAttachServiceImpl<T extends FileAttach, R extends GenericFileAttachRepository<T>> extends AbstractEntityServiceImpl<T, R> implements GenericFileAttachService<T, R> {

    private static final Logger log = LoggerFactory.getLogger(GenericFileAttachServiceImpl.class);

    @Setter
    @Resource
    private FileAttachConfig config;
    private FilenameStrategy defaultFilenameStrategy;

    @PostConstruct
    public void init() {
        if (StringUtils.equals("monthly", this.config.getFilenameStrategy())) {
            this.defaultFilenameStrategy = new MonthlyFilename();
        } else {
            this.defaultFilenameStrategy = new SimpleFilename();
        }

    }

    private T newFileAttachInstance() {
        try {
            return this.getFileAttachClass().newInstance();
        } catch (Exception e) {
            log.error(e.getLocalizedMessage(), e);
            throw new RuntimeException(e);
        }
    }

    public T saveFile(MultipartFile file) {
        return (T) this.saveFile(file, this.defaultFilenameStrategy);
    }

    public T saveFile(MultipartFile file, FilenameStrategy filenameStrategy) {
        if (null == file) {
            return null;
        } else if (0L == file.getSize()) {
            return null;
        } else {
            if (null == filenameStrategy) {
                filenameStrategy = this.defaultFilenameStrategy;
            }

            T attach = this.newFileAttachInstance();
            attach.setName(file.getOriginalFilename());
            attach.setContentType(file.getContentType());
            attach.setExtension(org.springframework.util.StringUtils.getFilenameExtension(file.getOriginalFilename()));
            File root = new File(this.config.getUpload());
            String subDir = filenameStrategy.getSubDirectory();
            File saveDir;
            if (!org.springframework.util.StringUtils.isEmpty(subDir)) {
                saveDir = new File(root, subDir);
            } else {
                saveDir = root;
            }

            if (!saveDir.isDirectory() && !saveDir.mkdirs()) {
                throw new RuntimeException("無法建立目錄 " + saveDir);
            } else {
                String targetBasename = filenameStrategy.getBasename() + "." + attach.getExtension();
                File targetFile = new File(saveDir, targetBasename);

                try {
                    file.transferTo(targetFile);
                    if (!org.springframework.util.StringUtils.isEmpty(subDir)) {
                        attach.setPath(subDir + "/" + targetBasename);
                    } else {
                        attach.setPath(targetBasename);
                    }

                    return attach;
                } catch (Exception e) {
                    log.error(e.getLocalizedMessage());
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public T save(MultipartFile file) {
        return (T) this.save(file, this.defaultFilenameStrategy);
    }

    public T save(MultipartFile file, FilenameStrategy filenameStrategy) {
        if (null == filenameStrategy) {
            filenameStrategy = this.defaultFilenameStrategy;
        }

        T target = this.saveFile(file, filenameStrategy);
        if (target != null) {
            target = (T) (((GenericFileAttachRepository) this.getBaseRepository()).save(target));
        }

        return target;
    }

    public T update(T source) {
        return (T) this.update(source, this.defaultFilenameStrategy);
    }

    public T update(T source, FilenameStrategy filenameStrategy) {
        T target = null;
        if (null == source) {
            return null;
        } else {
            if (null == filenameStrategy) {
                filenameStrategy = this.defaultFilenameStrategy;
            }

            if (!org.springframework.util.StringUtils.isEmpty(source.getId())) {
                Optional<T> optionalTarget = ((GenericFileAttachRepository) this.getBaseRepository()).findById(source.getId());
                if (!optionalTarget.isPresent()) {
                    throw new RuntimeException(String.format("FileAttach.id(%s)不存在", source.getId()));
                }

                target = (T) (optionalTarget.get());
                if (source.getFile() != null && !source.getFile().isEmpty()) {
                    File oldFile = new File(this.config.getUpload(), target.getPath());

                    try {
                        FileUtils.forceDelete(oldFile);
                    } catch (IOException e) {
                        log.debug(e.getLocalizedMessage());
                    }

                    T tmp = this.saveFile(source.getFile(), filenameStrategy);
                    if (tmp != null) {
                        if (!org.springframework.util.StringUtils.isEmpty(source.getName())) {
                            target.setName(source.getName());
                        } else {
                            target.setName(tmp.getName());
                        }

                        target.setContentType(tmp.getContentType());
                        target.setExtension(tmp.getExtension());
                        target.setPath(tmp.getPath());
                        target.setNote(source.getNote());
                        target = (T) (((GenericFileAttachRepository) this.getBaseRepository()).save(target));
                    }
                } else if (source.isDeleted()) {
                    this.getBaseRepository().delete(target);
                    target.setDeleted(true);
                } else {
                    target = this.saveNameAndNoteByTheWay(source, target);
                }
            } else {
                T tmp = this.saveFile(source.getFile(), filenameStrategy);
                if (tmp != null) {
                    target = this.saveNameAndNoteByTheWay(source, tmp);
                }
            }

            this.beforeUpdate(source, target);
            return target;
        }
    }

    private T saveNameAndNoteByTheWay(T source, T target) {
        if (!org.springframework.util.StringUtils.isEmpty(source.getName())) {
            target.setName(source.getName());
        }

        target.setNote(source.getNote());
        return (T) (((GenericFileAttachRepository) this.getBaseRepository()).save(target));
    }

    public T getOne(String id) {
        return (T) (((GenericFileAttachRepository) this.getBaseRepository()).getById(id));
    }

    public T fetchAndUpdateBy(T source) {
        return source;
    }

    public void update(List<T> sources, List<T> targets) {
        if (sources != null && !sources.isEmpty()) {
            for (T source : sources) {
                if (source.isDeleted()) {
                    this.delete(targets, source.getId());
                } else {
                    T result = this.update(source);
                    if (null != result && !targets.contains(result)) {
                        targets.add(result);
                    }
                }
            }
        }

    }

    public void updateAttachs(FileAttachable<T> source) {
        List<T> attachs = new ArrayList();
        this.update(source.getAttachs(), attachs);
        source.setAttachs(attachs);
    }

    public void download(String id, HttpServletResponse response) {
        T attach = this.getOne(id);
        if (attach != null && !StringUtils.isEmpty(attach.getPath())) {
            File source = new File(this.config.getUpload(), attach.getPath());

            try (InputStream input = new FileInputStream(source)) {
                OutputStream output = response.getOutputStream();
                Throwable var8 = null;

                try {
                    String basename = attach.getName();
                    if (!StringUtils.endsWith(basename, attach.getExtension())) {
                        basename = basename + "." + attach.getExtension();
                    }

                    response.setContentType(attach.getContentType());
                    response.setHeader("Content-Disposition", UrlUtils.getFileEmbedHeader(basename));
                    IOUtils.copy(input, output);
                    response.flushBuffer();
                } catch (Throwable var33) {
                    var8 = var33;
                    throw var33;
                } finally {
                    if (output != null) {
                        if (var8 != null) {
                            try {
                                output.close();
                            } catch (Throwable var32) {
                                var8.addSuppressed(var32);
                            }
                        } else {
                            output.close();
                        }
                    }

                }
            } catch (Exception e) {
                log.debug(e.getLocalizedMessage());
            }
        }

    }

    public ResponseEntity<org.springframework.core.io.Resource> getResponseEntityById(String id) {
        T attach = this.getOne(id);
        if (attach != null && !org.springframework.util.StringUtils.isEmpty(attach.getPath())) {
            File source = new File(this.config.getUpload(), attach.getPath());
            org.springframework.core.io.Resource resource = new FileSystemResource(source);
            String basename = attach.getName();
            if (!StringUtils.endsWith(basename, attach.getExtension())) {
                basename = basename + "." + attach.getExtension();
            }

            return ResponseEntity.ok().contentType(MediaType.parseMediaType(attach.getContentType())).contentLength(source.length()).header("Content-Disposition", new String[]{UrlUtils.getFileEmbedHeader(basename)}).body(resource);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    public T delete(Collection<T> attaches, String id) {
        Iterator<T> attachIterator = attaches.iterator();

        while (attachIterator.hasNext()) {
            T attach = (T) (attachIterator.next());
            if (StringUtils.equals(attach.getId(), id)) {
                attachIterator.remove();
                this.getBaseRepository().delete(attach);
                return attach;
            }
        }

        return null;
    }

    public File convertToFile(T attach) {
        return new File(this.config.getUpload(), attach.getPath());
    }

}
