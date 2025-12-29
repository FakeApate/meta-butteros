# 99-sane-defaults.sh
if [ "${TERM##*-}" = "256color" ]; then
    if [[ ${EUID} == 0 ]] ; then
        PS1='\[\033[48;2;221;75;57;38;2;255;255;255m\] \$ \[\033[48;2;0;135;175;38;2;221;75;57m\]\[\033[48;2;0;135;175;38;2;255;255;255m\] \h \[\033[48;2;83;85;85;38;2;0;135;175m\]\[\033[48;2;83;85;85;38;2;255;255;255m\] \w \[\033[49;38;2;83;85;85m\]\[\033[00m\] '
    else
        PS1='\[\033[48;2;105;121;16;38;2;255;255;255m\] \$ \[\033[48;2;0;135;175;38;2;105;121;16m\]\[\033[48;2;0;135;175;38;2;255;255;255m\] \u@\h \[\033[48;2;83;85;85;38;2;0;135;175m\]\[\033[48;2;83;85;85;38;2;255;255;255m\] \w \[\033[49;38;2;83;85;85m\]\[\033[00m\] '
    fi
fi

export LS_OPTIONS='--color=auto'    # Enable colors
alias cp="cp -i"                    # Confirm before overwriting something
alias df='df -h'                    # Human-readable sizes
alias free='free -m'                # Show sizes in MB
alias ls='ls $LS_OPTIONS'           # Enable colors for ls
alias ll='ls -alh'                  # Only usuable ls options          
