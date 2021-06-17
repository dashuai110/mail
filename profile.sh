#!/bin/bash

# 打印日志
log() {
    local message=$1
    if [ -n "${message}" ]
    then
        echo "TPF: ${message}"
    fi
}

# 查找Dockerfile
find_dockerfile() {
    files=`find . -maxdepth 4 -type f -name Dockerfile ! -path "./after/*" ! -path "./front/*" ! -path "./python/*"`
}

# 替换profile
replace_profile() {
    local final_profile=$1
    if [ -z "${final_profile}" ]
    then
        log "给定profile为空，无法进行替换"
        return 101
    fi
    log "查找Dockerfile"
    find_dockerfile
    if [ -z "${files}" ]
    then
        log "未查找到Dockerfile文件，无法进行替换"
        return 102
    else
        log "替换文件如下："
        log "${files}"
    fi
    for file in ${files}
    do
        sed -i "s/SPRING_PROFILES_ACTIVE=.*$/SPRING_PROFILES_ACTIVE=\"${final_profile}\"/g" ${file}
    done
}

# 主流程
main() {
    log "开始替换profile"
    files=""
    replace_profile "$1"
    if [ "$?" != "0" ]
    then
        log "替换profile失败"
        return 100
    else
        log "替换profile成功"
    fi
}

new_profile=$1

main ${new_profile}
